package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SmileyAngry: ImageVector
    get() {
        if (_SmileyAngry != null) {
            return _SmileyAngry!!
        }
        _SmileyAngry = ImageVector.Builder(
            name = "SmileyAngry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(80f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 140f)
                close()
                moveToRelative(78.66f, 48.43f)
                arcToRelative(8f, 8f, 0f, false, true, -11.09f, 2.23f)
                curveTo(141.07f, 186.34f, 136f, 184f, 128f, 184f)
                reflectiveCurveToRelative(-13.07f, 2.34f, -19.57f, 6.66f)
                arcToRelative(8f, 8f, 0f, false, true, -8.86f, -13.32f)
                curveTo(108f, 171.73f, 116.06f, 168f, 128f, 168f)
                reflectiveCurveToRelative(20f, 3.73f, 28.43f, 9.34f)
                arcTo(8f, 8f, 0f, false, true, 158.66f, 188.43f)
                close()
                moveTo(164f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 152f)
                close()
                moveToRelative(16.44f, -57.34f)
                lineToRelative(-48f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8.88f, 0f)
                lineToRelative(-48f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 8.88f, -13.32f)
                lineTo(128f, 110.39f)
                lineToRelative(43.56f, -29f)
                arcToRelative(8f, 8f, 0f, false, true, 8.88f, 13.32f)
                close()
            }
        }.build()
        return _SmileyAngry!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyAngry: ImageVector? = null
