package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagOff28: ImageVector
    get() {
        if (_FlagOff28 != null) {
            return _FlagOff28!!
        }
        _FlagOff28 = ImageVector.Builder(
            name = "FlagOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.4f, 1.55f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(20f, 20f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.13f)
                lineToRelative(-0.08f, -0.07f)
                lineTo(17.94f, 18f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(4.06f)
                lineTo(2.47f, 2.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(-0.07f, 0.08f)
                close()
                moveTo(7.06f, 3f)
                horizontalLineToRelative(16.19f)
                curveToRelative(0.56f, 0f, 0.9f, 0.58f, 0.68f, 1.06f)
                lineToRelative(-0.05f, 0.09f)
                lineToRelative(-4f, 6.35f)
                lineToRelative(4f, 6.35f)
                curveToRelative(0.3f, 0.47f, 0f, 1.07f, -0.53f, 1.14f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(-3.52f, -5.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, -0.7f)
                lineToRelative(0.06f, -0.1f)
                lineToRelative(3.52f, -5.6f)
                horizontalLineTo(8.56f)
                lineTo(7.06f, 3f)
                close()
                moveTo(5.5f, 5.56f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(10.94f)
                lineTo(5.5f, 5.56f)
                close()
            }
        }.build()
        return _FlagOff28!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff28: ImageVector? = null
