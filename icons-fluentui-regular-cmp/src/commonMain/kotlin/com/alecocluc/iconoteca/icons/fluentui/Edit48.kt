package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Edit48: ImageVector
    get() {
        if (_Edit48 != null) {
            return _Edit48!!
        }
        _Edit48 = ImageVector.Builder(
            name = "Edit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.97f, 6.02f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -9.76f, 0f)
                lineTo(8.04f, 30.2f)
                arcToRelative(6f, 6f, 0f, false, false, -1.57f, 2.75f)
                lineToRelative(-2.43f, 9.49f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.52f, 1.52f)
                lineToRelative(9.49f, -2.42f)
                arcToRelative(6f, 6f, 0f, false, false, 2.76f, -1.58f)
                lineTo(41.97f, 15.8f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, 0f, -9.77f)
                close()
                moveToRelative(-8f, 1.77f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 6.24f, 6.23f)
                lineTo(38f, 16.23f)
                lineTo(31.77f, 10f)
                lineToRelative(2.2f, -2.2f)
                close()
                moveTo(30f, 11.77f)
                lineTo(36.23f, 18f)
                lineToRelative(-20.2f, 20.2f)
                curveToRelative(-0.44f, 0.44f, -1f, 0.76f, -1.6f, 0.91f)
                lineToRelative(-7.45f, 1.9f)
                lineToRelative(1.9f, -7.44f)
                curveToRelative(0.16f, -0.6f, 0.48f, -1.16f, 0.93f, -1.6f)
                lineTo(30f, 11.76f)
                close()
            }
        }.build()
        return _Edit48!!
    }

@Suppress("ObjectPropertyName")
private var _Edit48: ImageVector? = null
