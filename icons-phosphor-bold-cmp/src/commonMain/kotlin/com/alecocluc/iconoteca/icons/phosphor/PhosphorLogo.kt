package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PhosphorLogo: ImageVector
    get() {
        if (_PhosphorLogo != null) {
            return _PhosphorLogo!!
        }
        _PhosphorLogo = ImageVector.Builder(
            name = "PhosphorLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 96f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, -76f, -76f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 32f)
                verticalLineTo(160f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(171.89f)
                arcTo(76.09f, 76.09f, 0f, false, false, 220f, 96f)
                close()
                moveTo(76f, 77.81f)
                lineTo(115.48f, 148f)
                horizontalLineTo(76f)
                close()
                moveToRelative(48f, 36.38f)
                lineTo(84.52f, 44f)
                horizontalLineTo(124f)
                close()
                moveTo(77.22f, 172f)
                horizontalLineTo(124f)
                verticalLineToRelative(46.79f)
                arcTo(60.18f, 60.18f, 0f, false, true, 77.22f, 172f)
                close()
                moveTo(148f, 147.83f)
                verticalLineTo(44.17f)
                arcToRelative(52f, 52f, 0f, false, true, 0f, 103.66f)
                close()
            }
        }.build()
        return _PhosphorLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PhosphorLogo: ImageVector? = null
