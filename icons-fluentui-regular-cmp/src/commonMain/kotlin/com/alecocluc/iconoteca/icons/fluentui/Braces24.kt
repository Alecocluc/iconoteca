package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Braces24: ImageVector
    get() {
        if (_Braces24 != null) {
            return _Braces24!!
        }
        _Braces24 = ImageVector.Builder(
            name = "Braces24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                curveTo(6.56f, 4.5f, 6f, 5.06f, 6f, 5.75f)
                verticalLineToRelative(4.3f)
                curveToRelative(0f, 0.75f, -0.3f, 1.45f, -0.8f, 1.95f)
                curveToRelative(0.5f, 0.5f, 0.8f, 1.2f, 0.8f, 1.94f)
                verticalLineToRelative(4.31f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineToRelative(-4.3f)
                curveToRelative(0f, -0.55f, -0.34f, -1.02f, -0.85f, -1.2f)
                lineToRelative(-0.14f, -0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.42f)
                lineToRelative(0.14f, -0.05f)
                curveToRelative(0.5f, -0.17f, 0.85f, -0.64f, 0.85f, -1.18f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(15f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.75f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(4.3f)
                curveToRelative(0f, 0.75f, 0.3f, 1.45f, 0.8f, 1.95f)
                curveToRelative(-0.5f, 0.5f, -0.8f, 1.2f, -0.8f, 1.94f)
                verticalLineToRelative(4.31f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineToRelative(-4.3f)
                curveToRelative(0f, -0.55f, 0.34f, -1.02f, 0.85f, -1.2f)
                lineToRelative(0.14f, -0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-0.14f, -0.05f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.85f, -1.18f)
                verticalLineTo(5.75f)
                close()
            }
        }.build()
        return _Braces24!!
    }

@Suppress("ObjectPropertyName")
private var _Braces24: ImageVector? = null
