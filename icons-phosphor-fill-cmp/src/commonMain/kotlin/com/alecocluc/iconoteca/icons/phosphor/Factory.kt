package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 208f)
                horizontalLineTo(224f)
                verticalLineTo(136f)
                curveToRelative(0f, -0.05f, 0f, -0.09f, 0f, -0.14f)
                reflectiveCurveToRelative(0f, -0.29f, 0f, -0.43f)
                reflectiveCurveToRelative(0f, -0.28f, 0f, -0.41f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, 0f, -0.15f)
                lineToRelative(-15f, -105.13f)
                arcTo(16.08f, 16.08f, 0f, false, false, 193.06f, 16f)
                horizontalLineTo(174.94f)
                arcTo(16.08f, 16.08f, 0f, false, false, 159.1f, 29.74f)
                lineToRelative(-11.56f, 80.91f)
                lineTo(108.8f, 81.6f)
                arcTo(8f, 8f, 0f, false, false, 96f, 88f)
                verticalLineToRelative(32f)
                lineTo(44.8f, 81.6f)
                arcTo(8f, 8f, 0f, false, false, 32f, 88f)
                verticalLineTo(208f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(108f, 184f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(68f, 0f)
                horizontalLineTo(148f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(-5.33f, -56f)
                lineToRelative(-8.53f, -6.4f)
                lineTo(174.94f, 32f)
                horizontalLineToRelative(18.12f)
                lineToRelative(13.72f, 96f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
