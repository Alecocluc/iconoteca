package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RamenDining: ImageVector
    get() {
        if (_RamenDining != null) {
            return _RamenDining!!
        }
        _RamenDining = ImageVector.Builder(
            name = "RamenDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2.84f)
                curveToRelative(0f, -0.45f, -0.39f, -0.79f, -0.83f, -0.75f)
                lineTo(4.89f, 3.9f)
                curveToRelative(-0.51f, 0.05f, -0.89f, 0.48f, -0.89f, 0.99f)
                verticalLineTo(12f)
                horizontalLineToRelative(-0.92f)
                curveToRelative(-0.6f, 0f, -1.08f, 0.53f, -1f, 1.13f)
                curveToRelative(0.44f, 3.2f, 2.75f, 5.87f, 5.92f, 7.12f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.75f)
                curveToRelative(3.17f, -1.25f, 5.48f, -3.92f, 5.92f, -7.12f)
                curveToRelative(0.08f, -0.6f, -0.4f, -1.13f, -1f, -1.13f)
                horizontalLineTo(10.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(10.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineTo(10.5f)
                verticalLineTo(4.78f)
                lineToRelative(10.83f, -1.19f)
                curveToRelative(0.38f, -0.05f, 0.67f, -0.37f, 0.67f, -0.75f)
                close()
                moveTo(6.5f, 5.22f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(5.34f)
                lineToRelative(1f, -0.12f)
                close()
                moveTo(5.5f, 8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                close()
                moveTo(9f, 12f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -5.5f)
                horizontalLineTo(8f)
                verticalLineTo(5.06f)
                lineToRelative(1f, -0.11f)
                verticalLineTo(6.5f)
                close()
            }
        }.build()
        return _RamenDining!!
    }

@Suppress("ObjectPropertyName")
private var _RamenDining: ImageVector? = null
