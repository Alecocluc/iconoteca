package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ExpandMore: ImageVector
    get() {
        if (_ExpandMore != null) {
            return _ExpandMore!!
        }
        _ExpandMore = ImageVector.Builder(
            name = "ExpandMore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.88f, 9.29f)
                lineTo(12f, 13.17f)
                lineTo(8.12f, 9.29f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                curveToRelative(-0.39f, -0.38f, -1.03f, -0.39f, -1.42f, 0f)
                close()
            }
        }.build()
        return _ExpandMore!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandMore: ImageVector? = null
