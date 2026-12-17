package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People32: ImageVector
    get() {
        if (_People32 != null) {
            return _People32!!
        }
        _People32 = ImageVector.Builder(
            name = "People32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 16f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveTo(23f, 16f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(5f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 27f, 10.5f, 27f)
                reflectiveCurveToRelative(8.5f, -5.85f, 8.5f, -5.85f)
                verticalLineTo(21f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(18f, 7f)
                curveToRelative(-1.46f, 0f, -2.6f, -0.2f, -3.52f, -0.51f)
                arcToRelative(7.03f, 7.03f, 0f, false, false, 1.02f, -3.23f)
                verticalLineTo(21f)
                curveToRelative(0f, -1.15f, -0.44f, -2.2f, -1.15f, -3f)
                horizontalLineToRelative(8.24f)
                arcToRelative(2.4f, 2.4f, 0f, false, true, 2.4f, 2.4f)
                reflectiveCurveToRelative(0f, 4.6f, -7f, 4.6f)
                close()
            }
        }.build()
        return _People32!!
    }

@Suppress("ObjectPropertyName")
private var _People32: ImageVector? = null
