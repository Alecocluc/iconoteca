package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito48: ImageVector
    get() {
        if (_Incognito48 != null) {
            return _Incognito48!!
        }
        _Incognito48 = ImageVector.Builder(
            name = "Incognito48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.5f, 24f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -8.37f, 10f)
                horizontalLineToRelative(-4.26f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0.07f, -2.5f)
                horizontalLineToRelative(4.12f)
                arcTo(8.5f, 8.5f, 0f, false, true, 34.5f, 24f)
                close()
                moveToRelative(-21f, 2.5f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(21f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(30.44f, 7f)
                curveToRelative(2.5f, 0f, 4.77f, 1.5f, 5.75f, 3.8f)
                lineToRelative(3.5f, 8.21f)
                lineToRelative(0.07f, 0.18f)
                lineToRelative(0.1f, 0.3f)
                arcToRelative(39.12f, 39.12f, 0f, false, true, 2.24f, 0.56f)
                horizontalLineToRelative(0.02f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.74f, 2.4f)
                lineToRelative(-0.03f, -0.02f)
                arcToRelative(12.18f, 12.18f, 0f, false, false, -0.67f, -0.18f)
                lineToRelative(-1.5f, -0.34f)
                lineToRelative(-0.67f, -0.14f)
                arcTo(76.41f, 76.41f, 0f, false, false, 24f, 20.5f)
                curveToRelative(-5.85f, 0f, -10.37f, 0.54f, -13.34f, 1.06f)
                lineToRelative(-1.17f, 0.21f)
                arcToRelative(40.25f, 40.25f, 0f, false, false, -2.84f, 0.66f)
                lineToRelative(-0.03f, 0.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.74f, -2.38f)
                lineToRelative(0.22f, -0.07f)
                arcToRelative(23.39f, 23.39f, 0f, false, true, 2.04f, -0.5f)
                curveToRelative(0.05f, -0.16f, 0.1f, -0.32f, 0.17f, -0.48f)
                lineToRelative(3.5f, -8.2f)
                lineToRelative(0.1f, -0.22f)
                arcTo(6.25f, 6.25f, 0f, false, true, 17.55f, 7f)
                horizontalLineToRelative(12.88f)
                close()
            }
        }.build()
        return _Incognito48!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito48: ImageVector? = null
