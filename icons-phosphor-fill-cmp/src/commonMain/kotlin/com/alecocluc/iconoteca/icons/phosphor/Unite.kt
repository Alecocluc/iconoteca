package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Unite: ImageVector
    get() {
        if (_Unite != null) {
            return _Unite!!
        }
        _Unite = ImageVector.Builder(
            name = "Unite",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 160f)
                curveToRelative(0f, 3.2f, 0.16f, 6.37f, 0.47f, 9.49f)
                arcToRelative(80f, 80f, 0f, true, true, 105f, -105f)
                curveToRelative(-3.12f, -0.31f, -6.29f, -0.47f, -9.49f, -0.47f)
                arcTo(96.11f, 96.11f, 0f, false, false, 64f, 160f)
                close()
                moveTo(176f, 96f)
                arcToRelative(79.22f, 79.22f, 0f, false, false, -1.37f, -14.63f)
                arcTo(79.22f, 79.22f, 0f, false, false, 160f, 80f)
                arcToRelative(80.09f, 80.09f, 0f, false, false, -80f, 80f)
                arcToRelative(79.22f, 79.22f, 0f, false, false, 1.37f, 14.63f)
                arcTo(79.22f, 79.22f, 0f, false, false, 96f, 176f)
                arcTo(80.09f, 80.09f, 0f, false, false, 176f, 96f)
                close()
                moveToRelative(15.53f, -9.49f)
                curveToRelative(0.31f, 3.12f, 0.47f, 6.29f, 0.47f, 9.49f)
                arcToRelative(96.11f, 96.11f, 0f, false, true, -96f, 96f)
                curveToRelative(-3.2f, 0f, -6.37f, -0.16f, -9.49f, -0.47f)
                arcToRelative(80f, 80f, 0f, true, false, 105f, -105f)
                close()
            }
        }.build()
        return _Unite!!
    }

@Suppress("ObjectPropertyName")
private var _Unite: ImageVector? = null
