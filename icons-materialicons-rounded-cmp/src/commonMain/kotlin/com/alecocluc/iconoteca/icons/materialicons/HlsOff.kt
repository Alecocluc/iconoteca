package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HlsOff: ImageVector
    get() {
        if (_HlsOff != null) {
            return _HlsOff!!
        }
        _HlsOff = ImageVector.Builder(
            name = "HlsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.83f, 15f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.04f)
                curveToRelative(0.1f, 0.29f, 0.38f, 0.5f, 0.71f, 0.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineTo(19f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.71f, -0.5f)
                curveToRelative(-0.12f, 0f, -0.24f, 0.03f, -0.34f, 0.08f)
                lineTo(17.83f, 15f)
                close()
                moveToRelative(1.24f, 6.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineTo(6.58f, 9.4f)
                curveToRelative(-0.05f, 0.11f, -0.08f, 0.23f, -0.08f, 0.35f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2f)
                verticalLineTo(9.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveTo(3f, 9.34f, 3f, 9.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.42f)
                lineToRelative(2f, 2f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1.17f)
                lineToRelative(6.9f, 6.9f)
                close()
            }
        }.build()
        return _HlsOff!!
    }

@Suppress("ObjectPropertyName")
private var _HlsOff: ImageVector? = null
