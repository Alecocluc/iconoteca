package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RamenDining: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8.73f, 18.39f)
                lineToRelative(1.27f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.11f)
                lineToRelative(1.27f, -0.5f)
                curveToRelative(2.16f, -0.85f, 3.74f, -2.47f, 4.4f, -4.39f)
                horizontalLineTo(4.34f)
                curveToRelative(0.65f, 1.92f, 2.24f, 3.54f, 4.39f, 4.39f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3.51f)
                verticalLineTo(2f)
                lineTo(4f, 3.99f)
                verticalLineTo(12f)
                horizontalLineTo(2f)
                curveToRelative(0f, 3.69f, 2.47f, 6.86f, 6f, 8.25f)
                verticalLineTo(22f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1.75f)
                curveToRelative(3.53f, -1.39f, 6f, -4.56f, 6f, -8.25f)
                horizontalLineTo(10.5f)
                verticalLineTo(8f)
                horizontalLineTo(22f)
                verticalLineTo(6.5f)
                horizontalLineTo(10.5f)
                verticalLineTo(4.78f)
                lineTo(22f, 3.51f)
                close()
                moveTo(8f, 5.06f)
                lineToRelative(1f, -0.11f)
                verticalLineTo(6.5f)
                horizontalLineTo(8f)
                verticalLineTo(5.06f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveTo(5.5f, 5.34f)
                lineToRelative(1f, -0.11f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(5.34f)
                close()
                moveTo(5.5f, 8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-1f)
                verticalLineTo(8f)
                close()
                moveToRelative(14.16f, 6f)
                curveToRelative(-0.66f, 1.92f, -2.24f, 3.54f, -4.4f, 4.39f)
                lineToRelative(-1.26f, 0.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.11f)
                lineToRelative(-1.27f, -0.5f)
                curveToRelative(-2.16f, -0.85f, -3.74f, -2.47f, -4.4f, -4.39f)
                horizontalLineToRelative(15.33f)
                close()
            }
        }.build()
        return _RamenDining!!
    }

@Suppress("ObjectPropertyName")
private var _RamenDining: ImageVector? = null
