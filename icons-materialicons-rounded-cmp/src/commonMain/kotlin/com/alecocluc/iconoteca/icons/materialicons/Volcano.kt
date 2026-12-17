package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.49f, 8f)
                horizontalLineToRelative(-4.14f)
                curveToRelative(-0.82f, 0f, -1.55f, 0.5f, -1.86f, 1.26f)
                lineTo(9f, 13f)
                horizontalLineTo(7.3f)
                curveToRelative(-0.79f, 0f, -1.51f, 0.47f, -1.83f, 1.19f)
                lineToRelative(-2.22f, 5f)
                curveTo(2.66f, 20.51f, 3.63f, 22f, 5.08f, 22f)
                horizontalLineToRelative(14.27f)
                curveToRelative(1.33f, 0f, 2.29f, -1.27f, 1.92f, -2.55f)
                lineToRelative(-2.86f, -10f)
                arcTo(1.992f, 1.992f, 0f, false, false, 16.49f, 8f)
                close()
                moveTo(14f, 1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(5.66f, 2.34f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(1.41f, -1.41f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveToRelative(-8.49f, 1.42f)
                lineTo(9.76f, 3.34f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(1.41f, 1.41f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
