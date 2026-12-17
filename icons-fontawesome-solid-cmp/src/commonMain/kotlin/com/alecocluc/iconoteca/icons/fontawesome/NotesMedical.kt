package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NotesMedical: ImageVector
    get() {
        if (_NotesMedical != null) {
            return _NotesMedical!!
        }
        _NotesMedical = ImageVector.Builder(
            name = "NotesMedical",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 352f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(181.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, -6.7f, 45.3f, -18.7f)
                lineTo(493.3f, 290.7f)
                curveToRelative(12f, -12f, 18.7f, -28.3f, 18.7f, -45.3f)
                lineTo(512f, 64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(160f, 0f)
                curveTo(124.7f, 0f, 96f, 28.7f, 96f, 64f)
                lineToRelative(0f, 288f)
                close()
                moveTo(288f, 112f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(48f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -48f)
                lineToRelative(-48f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(48f, 120f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(0f, 106.7f, 0f, 120f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(264f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -328f)
                close()
            }
        }.build()
        return _NotesMedical!!
    }

@Suppress("ObjectPropertyName")
private var _NotesMedical: ImageVector? = null
