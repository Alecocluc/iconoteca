package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CloudWarning: ImageVector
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
                moveTo(160f, 44f)
                arcTo(84.11f, 84.11f, 0f, false, false, 83.59f, 93.12f)
                arcTo(60.71f, 60.71f, 0f, false, false, 72f, 92f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, 120f)
                horizontalLineToRelative(88f)
                arcToRelative(84f, 84f, 0f, false, false, 0f, -168f)
                close()
                moveToRelative(0f, 160f)
                horizontalLineTo(72f)
                arcToRelative(52f, 52f, 0f, true, true, 8.55f, -103.3f)
                arcTo(83.66f, 83.66f, 0f, false, false, 76f, 128f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(76f, 76f, 0f, true, true, 76f, 76f)
                close()
                moveToRelative(-4f, -76f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(12f, 36f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 168f, 164f)
                close()
            }
        }.build()
        return _CloudWarning!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWarning: ImageVector? = null
