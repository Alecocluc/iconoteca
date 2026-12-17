package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff24: ImageVector
    get() {
        if (_PersonCircleOff24 != null) {
            return _PersonCircleOff24!!
        }
        _PersonCircleOff24 = ImageVector.Builder(
            name = "PersonCircleOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(10f, 10f, 0f, false, true, -14.1f, -14.1f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(3.26f, 4.32f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 11.97f, 11.97f)
                lineToRelative(-1.77f, -1.77f)
                arcTo(5.47f, 5.47f, 0f, false, true, 12f, 18f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2.44f)
                lineTo(5.48f, 6.54f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 8.48f, 15.3f)
                lineToRelative(-1.1f, -1.1f)
                arcTo(8.5f, 8.5f, 0f, false, false, 7.79f, 4.6f)
                lineTo(6.71f, 3.53f)
                arcTo(9.95f, 9.95f, 0f, false, true, 12f, 2f)
                close()
                moveToRelative(3.5f, 10f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.32f)
                lineTo(15.18f, 12f)
                horizontalLineToRelative(0.32f)
                close()
                moveTo(12f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.64f, 4.96f)
                lineTo(9.79f, 6.6f)
                curveToRelative(0.5f, -0.67f, 1.3f, -1.11f, 2.21f, -1.11f)
                close()
            }
        }.build()
        return _PersonCircleOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff24: ImageVector? = null
