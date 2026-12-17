package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GeneratingTokens: ImageVector
    get() {
        if (_GeneratingTokens != null) {
            return _GeneratingTokens!!
        }
        _GeneratingTokens = ImageVector.Builder(
            name = "GeneratingTokens",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(0f, 11.5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveTo(6.34f, 9f, 6.75f, 9f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(10f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                close()
                moveTo(20.25f, 3.75f)
                lineToRelative(1.75f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.91f)
                lineToRelative(-1.75f, 0.79f)
                lineTo(19.46f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, 0f)
                lineToRelative(-0.79f, -1.75f)
                lineTo(16f, 5.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.91f)
                lineToRelative(1.75f, -0.79f)
                lineToRelative(0.79f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.91f, 0f)
                lineToRelative(0.8f, 1.75f)
                close()
                moveToRelative(0f, 14f)
                lineToRelative(1.75f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.91f)
                lineToRelative(-1.75f, 0.79f)
                lineToRelative(-0.79f, 1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, 0f)
                lineToRelative(-0.79f, -1.75f)
                lineToRelative(-1.76f, -0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.91f)
                lineToRelative(1.75f, -0.79f)
                lineToRelative(0.79f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.91f, 0f)
                lineToRelative(0.8f, 1.75f)
                close()
            }
        }.build()
        return _GeneratingTokens!!
    }

@Suppress("ObjectPropertyName")
private var _GeneratingTokens: ImageVector? = null
