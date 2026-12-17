package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Merge: ImageVector
    get() {
        if (_Merge != null) {
            return _Merge!!
        }
        _Merge = ImageVector.Builder(
            name = "Merge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.71f, 7.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineTo(15.3f, 6.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(13f, 6.83f)
                verticalLineToRelative(5.1f)
                curveToRelative(0f, 1.06f, 0.42f, 2.08f, 1.17f, 2.83f)
                lineToRelative(4.12f, 4.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(12f, 15.41f)
                lineToRelative(-4.88f, 4.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(4.12f, -4.12f)
                curveToRelative(0.75f, -0.75f, 1.17f, -1.77f, 1.17f, -2.83f)
                verticalLineToRelative(-5.1f)
                lineToRelative(-0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                close()
            }
        }.build()
        return _Merge!!
    }

@Suppress("ObjectPropertyName")
private var _Merge: ImageVector? = null
