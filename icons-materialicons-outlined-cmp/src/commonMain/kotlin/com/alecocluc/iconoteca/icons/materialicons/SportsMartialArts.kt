package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SportsMartialArts: ImageVector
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
                moveToRelative(19.8f, 2f)
                lineToRelative(-8.2f, 6.7f)
                lineToRelative(-1.21f, -1.04f)
                lineToRelative(3.6f, -2.08f)
                lineTo(9.41f, 1f)
                lineTo(8f, 2.41f)
                lineToRelative(2.74f, 2.74f)
                lineTo(5f, 8.46f)
                lineToRelative(-1.19f, 4.29f)
                lineTo(6.27f, 17f)
                lineTo(8f, 16f)
                lineToRelative(-2.03f, -3.52f)
                lineToRelative(0.35f, -1.3f)
                lineTo(9.5f, 13f)
                lineToRelative(0.5f, 9f)
                horizontalLineToRelative(2f)
                lineToRelative(0.5f, -10f)
                lineTo(21f, 3.4f)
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
