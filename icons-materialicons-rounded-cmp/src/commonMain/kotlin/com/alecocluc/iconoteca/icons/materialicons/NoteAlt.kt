package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoteAlt: ImageVector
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
                moveTo(19f, 3f)
                horizontalLineToRelative(-4.18f)
                curveTo(14.4f, 1.84f, 13.3f, 1f, 12f, 1f)
                reflectiveCurveToRelative(-2.4f, 0.84f, -2.82f, 2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-7f, -0.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                reflectiveCurveToRelative(0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(8.9f, 17f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-1.43f)
                curveToRelative(0f, -0.13f, 0.05f, -0.26f, 0.15f, -0.35f)
                lineToRelative(5.81f, -5.81f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(-5.83f, 5.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.14f)
                close()
                moveToRelative(7.95f, -7.73f)
                lineToRelative(-1.06f, 1.06f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.71f, 0f)
                lineToRelative(1.41f, 1.41f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                close()
            }
        }.build()
        return _NoteAlt!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAlt: ImageVector? = null
