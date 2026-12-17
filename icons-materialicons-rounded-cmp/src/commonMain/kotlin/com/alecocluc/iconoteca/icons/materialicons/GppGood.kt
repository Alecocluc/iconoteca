package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GppGood: ImageVector
    get() {
        if (_GppGood != null) {
            return _GppGood!!
        }
        _GppGood = ImageVector.Builder(
            name = "GppGood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 2.26f)
                lineToRelative(-6f, 2.25f)
                curveTo(4.52f, 4.81f, 4f, 5.55f, 4f, 6.39f)
                verticalLineToRelative(4.71f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineTo(6.39f)
                arcToRelative(2f, 2f, 0f, false, false, -1.3f, -1.87f)
                lineToRelative(-6f, -2.25f)
                curveToRelative(-0.45f, -0.18f, -0.95f, -0.18f, -1.4f, -0.01f)
                close()
                moveToRelative(-1.07f, 12.57f)
                lineToRelative(-2.12f, -2.12f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.54f, -3.54f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-4.24f, 4.24f)
                curveToRelative(-0.38f, 0.4f, -1.02f, 0.4f, -1.41f, 0.01f)
                close()
            }
        }.build()
        return _GppGood!!
    }

@Suppress("ObjectPropertyName")
private var _GppGood: ImageVector? = null
