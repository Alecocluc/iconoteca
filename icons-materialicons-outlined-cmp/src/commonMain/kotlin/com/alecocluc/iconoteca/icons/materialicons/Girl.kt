package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Girl: ImageVector
    get() {
        if (_Girl != null) {
            return _Girl!!
        }
        _Girl = ImageVector.Builder(
            name = "Girl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                reflectiveCurveTo(12.97f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-1.75f, 0.78f, -1.75f, 1.75f)
                reflectiveCurveTo(11.03f, 7.5f, 12f, 7.5f)
                close()
                moveToRelative(2f, 8.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineTo(8f)
                lineToRelative(2.38f, -6.38f)
                arcToRelative(1.733f, 1.733f, 0f, false, true, 3.24f, 0f)
                lineTo(16f, 16f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Girl!!
    }

@Suppress("ObjectPropertyName")
private var _Girl: ImageVector? = null
