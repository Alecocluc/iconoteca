package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.RemoveModerator: ImageVector
    get() {
        if (_RemoveModerator != null) {
            return _RemoveModerator!!
        }
        _RemoveModerator = ImageVector.Builder(
            name = "RemoveModerator",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 11.09f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                lineToRelative(-5.22f, 1.96f)
                lineToRelative(12.09f, 12.09f)
                curveToRelative(0.72f, -1.53f, 1.13f, -3.22f, 1.13f, -4.96f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(4f, 6.83f)
                verticalLineToRelative(4.26f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(1.72f, -0.43f, 3.28f, -1.36f, 4.55f, -2.62f)
                lineToRelative(3.23f, 3.23f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
            }
        }.build()
        return _RemoveModerator!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveModerator: ImageVector? = null
