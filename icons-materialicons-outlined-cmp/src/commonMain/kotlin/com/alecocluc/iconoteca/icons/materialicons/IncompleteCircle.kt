package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.IncompleteCircle: ImageVector
    get() {
        if (_IncompleteCircle != null) {
            return _IncompleteCircle!!
        }
        _IncompleteCircle = ImageVector.Builder(
            name = "IncompleteCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                curveToRelative(0f, 5.52f, -4.48f, 10f, -10f, 10f)
                reflectiveCurveTo(2f, 17.52f, 2f, 12f)
                curveToRelative(0f, -2.76f, 1.12f, -5.26f, 2.93f, -7.07f)
                lineTo(12f, 12f)
                verticalLineTo(2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                close()
            }
        }.build()
        return _IncompleteCircle!!
    }

@Suppress("ObjectPropertyName")
private var _IncompleteCircle: ImageVector? = null
