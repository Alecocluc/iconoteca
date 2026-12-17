package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudWarning: ImageVector
    get() {
        if (_CloudWarning != null) {
            return _CloudWarning!!
        }
        _CloudWarning = ImageVector.Builder(
            name = "CloudWarning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 36f)
                arcTo(92.09f, 92.09f, 0f, false, false, 79f, 84.36f)
                arcTo(68f, 68f, 0f, true, false, 72f, 220f)
                horizontalLineToRelative(88f)
                arcToRelative(92f, 92f, 0f, false, false, 0f, -184f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(72f)
                arcToRelative(44f, 44f, 0f, false, true, -1.82f, -88f)
                arcTo(91.86f, 91.86f, 0f, false, false, 68f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, 68f)
                close()
                moveToRelative(-12f, -76f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(28f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 160f)
                close()
            }
        }.build()
        return _CloudWarning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWarning: ImageVector? = null
