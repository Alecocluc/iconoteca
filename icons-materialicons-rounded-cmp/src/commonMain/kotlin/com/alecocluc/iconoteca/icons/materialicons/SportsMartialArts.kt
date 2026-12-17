package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsMartialArts: ImageVector
    get() {
        if (_SportsMartialArts != null) {
            return _SportsMartialArts!!
        }
        _SportsMartialArts = ImageVector.Builder(
            name = "SportsMartialArts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.06f, 2.6f)
                lineTo(11.6f, 8.7f)
                lineToRelative(-1.21f, -1.04f)
                lineToRelative(2.48f, -1.43f)
                arcToRelative(1f, 1f, 0f, false, false, 0.21f, -1.57f)
                lineToRelative(-2.95f, -2.95f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(2.03f, 2.03f)
                lineToRelative(-5.4f, 3.11f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.46f, 0.6f)
                lineToRelative(-0.96f, 3.49f)
                curveToRelative(-0.07f, 0.26f, -0.04f, 0.53f, 0.1f, 0.77f)
                lineToRelative(1.74f, 3.02f)
                curveToRelative(0.28f, 0.48f, 0.89f, 0.64f, 1.37f, 0.37f)
                curveToRelative(0.48f, -0.28f, 0.64f, -0.89f, 0.37f, -1.37f)
                lineToRelative(-1.53f, -2.66f)
                lineToRelative(0.36f, -1.29f)
                lineTo(9.5f, 13f)
                lineToRelative(0.44f, 8f)
                curveToRelative(0.03f, 0.56f, 0.49f, 1f, 1.05f, 1f)
                reflectiveCurveToRelative(1.02f, -0.44f, 1.05f, -1f)
                lineToRelative(0.45f, -9f)
                lineToRelative(7.87f, -7.96f)
                arcToRelative(0.972f, 0.972f, 0f, false, false, -1.3f, -1.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _SportsMartialArts!!
    }

@Suppress("ObjectPropertyName")
private var _SportsMartialArts: ImageVector? = null
