package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonPasskey48: ImageVector
    get() {
        if (_PersonPasskey48 != null) {
            return _PersonPasskey48!!
        }
        _PersonPasskey48 = ImageVector.Builder(
            name = "PersonPasskey48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(12.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(15.85f, 43.16f, 19.79f, 44f, 24f, 44f)
                curveToRelative(3.72f, 0f, 7.22f, -0.65f, 10f, -2.03f)
                verticalLineToRelative(-7.49f)
                arcTo(9f, 9f, 0f, false, true, 30.05f, 28f)
                horizontalLineToRelative(-17.8f)
                close()
                moveToRelative(19.82f, 0f)
                arcTo(7f, 7f, 0f, true, true, 41f, 33.71f)
                verticalLineTo(34f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(41f, 40f)
                lineToRelative(2.32f, 2.32f)
                arcToRelative(1f, 1f, 0f, false, true, 0.03f, 1.39f)
                lineToRelative(-3.64f, 3.96f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, 0.03f)
                lineToRelative(-1.97f, -1.96f)
                arcToRelative(1f, 1f, 0f, false, true, -0.29f, -0.71f)
                verticalLineToRelative(-11.7f)
                arcTo(7f, 7f, 0f, false, true, 32.07f, 28f)
                close()
                moveTo(41f, 26f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
            }
        }.build()
        return _PersonPasskey48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey48: ImageVector? = null
