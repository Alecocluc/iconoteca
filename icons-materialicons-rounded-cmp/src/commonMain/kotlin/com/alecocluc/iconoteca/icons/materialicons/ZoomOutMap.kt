package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ZoomOutMap: ImageVector
    get() {
        if (_ZoomOutMap != null) {
            return _ZoomOutMap!!
        }
        _ZoomOutMap = ImageVector.Builder(
            name = "ZoomOutMap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.85f, 3.85f)
                lineTo(17.3f, 5.3f)
                lineToRelative(-2.18f, 2.16f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0f, 1.42f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0f)
                lineTo(18.7f, 6.7f)
                lineToRelative(1.45f, 1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, -0.36f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineToRelative(-4.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, 0.85f)
                close()
                moveToRelative(-12f, 4.3f)
                lineTo(5.3f, 6.7f)
                lineToRelative(2.16f, 2.18f)
                curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                lineTo(6.7f, 5.3f)
                lineToRelative(1.45f, -1.45f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.79f, 3f)
                horizontalLineTo(3.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(4.29f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.36f)
                close()
                moveToRelative(4.3f, 12f)
                lineTo(6.7f, 18.7f)
                lineToRelative(2.18f, -2.16f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                lineTo(5.3f, 17.3f)
                lineToRelative(-1.45f, -1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineToRelative(4.29f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, -0.85f)
                close()
                moveToRelative(12f, -4.3f)
                lineTo(18.7f, 17.3f)
                lineToRelative(-2.16f, -2.18f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0f, 1.42f)
                lineToRelative(2.18f, 2.16f)
                lineToRelative(-1.45f, 1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-4.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.36f)
                close()
            }
        }.build()
        return _ZoomOutMap!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOutMap: ImageVector? = null
