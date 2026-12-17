package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HistoryDismiss20: ImageVector
    get() {
        if (_HistoryDismiss20 != null) {
            return _HistoryDismiss20!!
        }
        _HistoryDismiss20 = ImageVector.Builder(
            name = "HistoryDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(6f, 6f, 0f, false, true, 5.95f, 5.2f)
                curveToRelative(0.55f, 0.14f, 1.08f, 0.38f, 1.55f, 0.69f)
                arcTo(7.5f, 7.5f, 0f, false, false, 5f, 4.4f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.03f)
                arcTo(5.98f, 5.98f, 0f, false, true, 10f, 4f)
                close()
                moveToRelative(0.26f, 7f)
                arcToRelative(5.52f, 5.52f, 0f, false, true, 1.95f, -1.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(-0.37f, 6.5f)
                curveToRelative(-0.3f, -0.47f, -0.55f, -1f, -0.7f, -1.55f)
                arcTo(6f, 6f, 0f, false, true, 4f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, -0.06f)
                verticalLineTo(10f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 7.39f, 7.5f)
                close()
                moveToRelative(9.11f, -3f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _HistoryDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _HistoryDismiss20: ImageVector? = null
