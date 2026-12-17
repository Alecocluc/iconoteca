package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Peace: ImageVector
    get() {
        if (_Peace != null) {
            return _Peace!!
        }
        _Peace = ImageVector.Builder(
            name = "Peace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(92f, 100f)
                arcToRelative(91.44f, 91.44f, 0f, false, true, -14.44f, 49.43f)
                lineTo(132f, 125.92f)
                verticalLineTo(36.09f)
                arcTo(92.11f, 92.11f, 0f, false, true, 220f, 128f)
                close()
                moveTo(124f, 36.09f)
                verticalLineToRelative(89.83f)
                lineTo(50.44f, 177.43f)
                arcTo(92f, 92f, 0f, false, true, 124f, 36.09f)
                close()
                moveTo(55f, 184f)
                lineToRelative(69f, -48.29f)
                verticalLineToRelative(84.23f)
                arcTo(91.94f, 91.94f, 0f, false, true, 55f, 184f)
                close()
                moveToRelative(77f, 35.94f)
                verticalLineTo(135.68f)
                lineTo(201f, 184f)
                arcTo(91.94f, 91.94f, 0f, false, true, 132f, 219.91f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null
