package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeTs16: ImageVector
    get() {
        if (_CodeTs16 != null) {
            return _CodeTs16!!
        }
        _CodeTs16 = ImageVector.Builder(
            name = "CodeTs16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 6.51f)
                curveToRelative(0f, 0.41f, 0.45f, 0.65f, 1.51f, 1.05f)
                reflectiveCurveToRelative(2.49f, 0.93f, 2.49f, 2.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.84f, 1.86f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -1.93f, 0.64f)
                lineToRelative(-0.22f, 0.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.29f, -1.49f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.22f, -1.02f)
                curveToRelative(0f, -0.2f, 0.08f, -0.39f, 0.22f, -0.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 1.06f, 0f)
                curveToRelative(0.14f, 0.14f, 0.22f, 0.33f, 0.22f, 0.53f)
                curveToRelative(0f, 0.95f, 1.04f, 1f, 1.25f, 1f)
                curveToRelative(0.21f, 0f, 1.25f, -0.05f, 1.25f, -1f)
                curveToRelative(0f, -0.41f, -0.45f, -0.65f, -1.51f, -1.05f)
                curveToRelative(-1.05f, -0.4f, -2.49f, -0.93f, -2.49f, -2.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.84f, -1.86f)
                arcTo(2.48f, 2.48f, 0f, false, true, 10.53f, 4f)
                arcToRelative(2.44f, 2.44f, 0f, false, true, 1.88f, 0.64f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, 0.84f, 1.86f)
                curveToRelative(0f, 0.2f, -0.08f, 0.39f, -0.22f, 0.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -1.06f, 0f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.22f, -0.53f)
                curveToRelative(0f, -0.95f, -1.04f, -1f, -1.25f, -1f)
                curveToRelative(-0.2f, 0f, -1.25f, 0.05f, -1.25f, 1f)
                close()
                moveToRelative(-7f, -2.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.51f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _CodeTs16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeTs16: ImageVector? = null
