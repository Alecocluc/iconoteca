package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Incognito24: ImageVector
    get() {
        if (_Incognito24 != null) {
            return _Incognito24!!
        }
        _Incognito24 = ImageVector.Builder(
            name = "Incognito24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.12f, 4.61f)
                lineToRelative(2.11f, 4.64f)
                curveToRelative(0.41f, 0.08f, 0.82f, 0.17f, 1.2f, 0.27f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.36f, 1.45f)
                curveToRelative(-0.48f, -0.12f, -0.98f, -0.23f, -1.5f, -0.33f)
                arcToRelative(44.74f, 44.74f, 0f, false, false, -15.14f, 0f)
                curveToRelative(-0.52f, 0.1f, -1.02f, 0.21f, -1.5f, 0.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.36f, -1.45f)
                curveToRelative(0.39f, -0.1f, 0.79f, -0.2f, 1.2f, -0.27f)
                lineToRelative(2.1f, -4.64f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8.39f, 3f)
                horizontalLineToRelative(7.24f)
                curveToRelative(1.08f, 0f, 2.06f, 0.63f, 2.5f, 1.61f)
                close()
                moveTo(3.5f, 16.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, -4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 4.39f, 5.5f)
                horizontalLineToRelative(2.22f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -0.08f, -1.5f)
                horizontalLineToRelative(-2.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.47f, -4f)
                close()
                moveToRelative(8f, 4.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
            }
        }.build()
        return _Incognito24!!
    }

@Suppress("ObjectPropertyName")
private var _Incognito24: ImageVector? = null
