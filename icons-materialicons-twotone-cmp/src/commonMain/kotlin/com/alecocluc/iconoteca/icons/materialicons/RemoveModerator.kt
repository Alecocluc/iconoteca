package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RemoveModerator: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 11.09f)
                curveToRelative(0f, 4f, 2.55f, 7.7f, 6f, 8.83f)
                curveToRelative(1.17f, -0.38f, 2.24f, -1.07f, 3.14f, -1.95f)
                lineTo(6f, 8.83f)
                verticalLineToRelative(2.26f)
                close()
                moveToRelative(6f, -6.95f)
                lineTo(8.34f, 5.51f)
                lineToRelative(9.02f, 9.02f)
                curveToRelative(0.41f, -1.08f, 0.64f, -2.25f, 0.64f, -3.44f)
                verticalLineToRelative(-4.7f)
                lineToRelative(-6f, -2.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 4.14f)
                lineToRelative(6f, 2.25f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 1.19f, -0.23f, 2.36f, -0.64f, 3.44f)
                lineToRelative(1.51f, 1.51f)
                curveToRelative(0.72f, -1.53f, 1.13f, -3.22f, 1.13f, -4.95f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                lineToRelative(-5.22f, 1.96f)
                lineToRelative(1.55f, 1.55f)
                lineTo(12f, 4.14f)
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
                moveTo(12f, 19.92f)
                curveToRelative(-3.45f, -1.13f, -6f, -4.82f, -6f, -8.83f)
                verticalLineTo(8.83f)
                lineToRelative(9.14f, 9.14f)
                curveToRelative(-0.9f, 0.88f, -1.97f, 1.57f, -3.14f, 1.95f)
                close()
            }
        }.build()
        return _RemoveModerator!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveModerator: ImageVector? = null
