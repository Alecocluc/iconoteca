package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff24: ImageVector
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
                moveTo(8.5f, 12f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.97f, 1.86f, 4f, 5f, 4f)
                curveToRelative(1.57f, 0f, 2.82f, -0.5f, 3.68f, -1.26f)
                lineTo(10.94f, 12f)
                horizontalLineTo(8.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 8.48f, 15.3f)
                lineTo(17f, 13.82f)
                verticalLineToRelative(-0.32f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-0.32f)
                lineToRelative(-1.54f, -1.54f)
                arcTo(2.74f, 2.74f, 0f, true, false, 9.79f, 6.6f)
                lineTo(6.7f, 3.52f)
                arcTo(9.95f, 9.95f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _PersonCircleOff24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff24: ImageVector? = null
