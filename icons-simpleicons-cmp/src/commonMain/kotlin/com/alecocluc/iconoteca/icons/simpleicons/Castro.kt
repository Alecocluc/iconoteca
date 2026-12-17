package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Castro: ImageVector
    get() {
        if (_Castro != null) {
            return _Castro!!
        }
        _Castro = ImageVector.Builder(
            name = "Castro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.372f, 12f, 12f, 12f)
                curveToRelative(6.627f, 0f, 12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.002f, 13.991f)
                arcToRelative(2.052f, 2.052f, 0f, true, true, 0f, -4.105f)
                arcToRelative(2.052f, 2.052f, 0f, false, true, 0f, 4.105f)
                close()
                moveToRelative(4.995f, 4.853f)
                lineToRelative(-2.012f, -2.791f)
                arcToRelative(5.084f, 5.084f, 0f, true, false, -5.982f, 0.012f)
                lineToRelative(-2.014f, 2.793f)
                arcTo(8.526f, 8.526f, 0f, false, true, 11.979f, 3.42f)
                arcToRelative(8.526f, 8.526f, 0f, false, true, 8.526f, 8.526f)
                arcToRelative(8.511f, 8.511f, 0f, false, true, -3.512f, 6.898f)
                close()
            }
        }.build()
        return _Castro!!
    }

@Suppress("ObjectPropertyName")
private var _Castro: ImageVector? = null
