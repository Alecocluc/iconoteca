package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People20: ImageVector
    get() {
        if (_People20 != null) {
            return _People20!!
        }
        _People20 = ImageVector.Builder(
            name = "People20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 10f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, -6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 6.5f)
                close()
                moveToRelative(5.69f, 5.14f)
                curveToRelative(0.53f, 0.22f, 1.2f, 0.36f, 2.06f, 0.36f)
                curveToRelative(4f, 0f, 4f, -3f, 4f, -3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4.63f)
                curveToRelative(0.4f, 0.48f, 0.63f, 1.09f, 0.63f, 1.75f)
                verticalLineToRelative(0.36f)
                arcToRelative(2.94f, 2.94f, 0f, false, true, -0.02f, 0.25f)
                arcToRelative(4.62f, 4.62f, 0f, false, true, -0.54f, 1.78f)
                close()
                moveTo(17f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveTo(1.5f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                reflectiveCurveToRelative(0f, 4f, -5.25f, 4f)
                reflectiveCurveToRelative(-5.25f, -4f, -5.25f, -4f)
                close()
                moveToRelative(11.5f, 0.1f)
                verticalLineToRelative(0.07f)
                close()
            }
        }.build()
        return _People20!!
    }

@Suppress("ObjectPropertyName")
private var _People20: ImageVector? = null
