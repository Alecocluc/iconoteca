package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Drafts: ImageVector
    get() {
        if (_Drafts != null) {
            return _Drafts!!
        }
        _Drafts = ImageVector.Builder(
            name = "Drafts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.99f, 8f)
                curveToRelative(0f, -0.72f, -0.37f, -1.35f, -0.94f, -1.7f)
                lineTo(12f, 1f)
                lineTo(2.95f, 6.3f)
                curveTo(2.38f, 6.65f, 2f, 7.28f, 2f, 8f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                lineToRelative(-0.01f, -10f)
                close()
                moveTo(12f, 13f)
                lineTo(3.74f, 7.84f)
                lineTo(12f, 3f)
                lineToRelative(8.26f, 4.84f)
                lineTo(12f, 13f)
                close()
            }
        }.build()
        return _Drafts!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts: ImageVector? = null
