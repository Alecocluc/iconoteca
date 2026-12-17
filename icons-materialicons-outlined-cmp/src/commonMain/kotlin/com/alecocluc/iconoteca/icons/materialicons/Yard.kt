package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Yard: ImageVector
    get() {
        if (_Yard != null) {
            return _Yard!!
        }
        _Yard = ImageVector.Builder(
            name = "Yard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-3.31f, 0f, -6f, 2.69f, -6f, 6f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                close()
                moveTo(6f, 13f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(0f, -3.31f, -2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(2f, -1.97f)
                arcToRelative(1.562f, 1.562f, 0f, false, false, 2.45f, 1.28f)
                lineToRelative(-0.01f, 0.12f)
                curveToRelative(0f, 0.86f, 0.7f, 1.56f, 1.56f, 1.56f)
                reflectiveCurveToRelative(1.56f, -0.7f, 1.56f, -1.56f)
                lineToRelative(-0.01f, -0.12f)
                curveToRelative(0.25f, 0.17f, 0.56f, 0.28f, 0.89f, 0.28f)
                curveToRelative(0.86f, 0f, 1.56f, -0.7f, 1.56f, -1.56f)
                curveToRelative(0f, -0.62f, -0.37f, -1.16f, -0.89f, -1.41f)
                curveToRelative(0.52f, -0.24f, 0.89f, -0.78f, 0.89f, -1.4f)
                arcToRelative(1.562f, 1.562f, 0f, false, false, -2.45f, -1.28f)
                lineToRelative(0.01f, -0.12f)
                curveToRelative(0f, -0.86f, -0.7f, -1.56f, -1.56f, -1.56f)
                reflectiveCurveToRelative(-1.56f, 0.7f, -1.56f, 1.56f)
                lineToRelative(0.01f, 0.12f)
                arcTo(1.562f, 1.562f, 0f, false, false, 8f, 8.22f)
                curveToRelative(0f, 0.62f, 0.37f, 1.16f, 0.89f, 1.41f)
                curveToRelative(-0.52f, 0.24f, -0.89f, 0.78f, -0.89f, 1.4f)
                close()
                moveToRelative(4f, -2.97f)
                curveToRelative(0.86f, 0f, 1.56f, 0.7f, 1.56f, 1.56f)
                reflectiveCurveToRelative(-0.7f, 1.56f, -1.56f, 1.56f)
                reflectiveCurveToRelative(-1.56f, -0.7f, -1.56f, -1.56f)
                reflectiveCurveToRelative(0.7f, -1.56f, 1.56f, -1.56f)
                close()
                moveTo(20f, 4f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                moveToRelative(0f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _Yard!!
    }

@Suppress("ObjectPropertyName")
private var _Yard: ImageVector? = null
