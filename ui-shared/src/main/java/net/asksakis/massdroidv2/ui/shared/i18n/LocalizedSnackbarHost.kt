package net.asksakis.massdroidv2.ui.shared.i18n

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * `SnackbarHost` 的替身。
 *
 * Material 自带的实现用它自己的 Text 画消息，绕过了翻译层 —— 这也是「Couldn't play that」
 * 这类提示一直是英文的原因。这里照抄默认外观（同一个 Snackbar 布局、同一套默认配色），
 * 只把消息、动作按钮文字换成会翻译的 [Text]。
 */
@Composable
fun LocalizedSnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    SnackbarHost(hostState = hostState, modifier = modifier) { data ->
        Snackbar(
            action = data.visuals.actionLabel?.let { label ->
                {
                    TextButton(onClick = { data.performAction() }) { Text(label) }
                }
            },
            dismissAction = if (data.visuals.withDismissAction) {
                {
                    IconButton(onClick = { data.dismiss() }) {
                        Icon(Icons.Filled.Close, contentDescription = null)
                    }
                }
            } else {
                null
            },
            containerColor = SnackbarDefaults.color,
            contentColor = SnackbarDefaults.contentColor,
            actionContentColor = SnackbarDefaults.actionContentColor,
            dismissActionContentColor = SnackbarDefaults.dismissActionContentColor
        ) {
            Text(data.visuals.message)
        }
    }
}
