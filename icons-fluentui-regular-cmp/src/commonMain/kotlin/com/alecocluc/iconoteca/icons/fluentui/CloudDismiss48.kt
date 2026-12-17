package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudDismiss48: ImageVector
    get() {
        if (_CloudDismiss48 != null) {
            return _CloudDismiss48!!
        }
        _CloudDismiss48 = ImageVector.Builder(
            name = "CloudDismiss48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -9.5f, 9.72f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.28f)
                horizontalLineTo(11.5f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(9.74f)
                curveToRelative(-0.16f, 0.8f, -0.24f, 1.64f, -0.24f, 2.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 0f, -17f)
                horizontalLineToRelative(0.54f)
                arcToRelative(12f, 12f, 0f, false, true, 23.92f, 0f)
                horizontalLineToRelative(0.54f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 8.39f, 9.9f)
                arcTo(13.07f, 13.07f, 0f, false, false, 42.3f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, -5.81f, -4.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, -1.28f)
                verticalLineTo(18f)
                arcTo(9.5f, 9.5f, 0f, false, false, 24f, 8.5f)
                close()
                moveTo(45f, 34f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-5.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(34f, 32.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(32.58f, 34f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(34f, 35.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(35.42f, 34f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _CloudDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDismiss48: ImageVector? = null
