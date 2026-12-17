package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoteAlt: ImageVector
    get() {
        if (_NoteAlt != null) {
            return _NoteAlt!!
        }
        _NoteAlt = ImageVector.Builder(
            name = "NoteAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineToRelative(-6.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveToRelative(-9f, -0.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(9.1f, 17f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.14f)
                lineToRelative(5.96f, -5.96f)
                lineToRelative(2.12f, 2.12f)
                lineTo(9.1f, 17f)
                close()
                moveToRelative(8.1f, -8.09f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-2.13f, -2.12f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.13f, 2.12f)
                close()
            }
        }.build()
        return _NoteAlt!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAlt: ImageVector? = null
