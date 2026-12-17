package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VideoStable: ImageVector
    get() {
        if (_VideoStable != null) {
            return _VideoStable!!
        }
        _VideoStable = ImageVector.Builder(
            name = "VideoStable",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.96f, 4.01f)
                horizontalLineToRelative(-16f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(20f, 6f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.42f, 9.01f)
                lineTo(7.92f, 6.18f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.22f, 0.7f)
                lineToRelative(-1.85f, 6.87f)
                curveToRelative(-0.14f, 0.53f, 0.17f, 1.08f, 0.71f, 1.23f)
                lineToRelative(10.5f, 2.83f)
                curveToRelative(0.53f, 0.14f, 1.08f, -0.17f, 1.23f, -0.71f)
                lineToRelative(1.85f, -6.87f)
                curveToRelative(0.13f, -0.53f, -0.19f, -1.08f, -0.72f, -1.22f)
                close()
            }
        }.build()
        return _VideoStable!!
    }

@Suppress("ObjectPropertyName")
private var _VideoStable: ImageVector? = null
