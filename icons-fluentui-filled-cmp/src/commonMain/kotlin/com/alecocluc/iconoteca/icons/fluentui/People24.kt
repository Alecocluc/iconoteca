package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People24: ImageVector
    get() {
        if (_People24 != null) {
            return _People24!!
        }
        _People24 = ImageVector.Builder(
            name = "People24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 21f, 8f, 21f)
                reflectiveCurveToRelative(6f, -4.5f, 6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(17f, 19.5f)
                arcToRelative(7.33f, 7.33f, 0f, false, true, -2.75f, -0.46f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.75f, -2.49f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.87f, -0.34f, -1.66f, -0.9f, -2.25f)
                horizontalLineTo(19.8f)
                curveToRelative(1.22f, 0f, 2.2f, 0.98f, 2.2f, 2.2f)
                curveToRelative(0f, 0f, 0f, 3.3f, -5f, 3.3f)
                close()
            }
        }.build()
        return _People24!!
    }

@Suppress("ObjectPropertyName")
private var _People24: ImageVector? = null
