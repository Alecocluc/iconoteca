package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Apps24: ImageVector
    get() {
        if (_Apps24 != null) {
            return _Apps24!!
        }
        _Apps24 = ImageVector.Builder(
            name = "Apps24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.5f, 2.33f)
                lineToRelative(3.17f, 3.18f)
                curveToRelative(0.88f, 0.88f, 0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(-2.58f, 2.59f)
                arcTo(2.25f, 2.25f, 0f, false, true, 21f, 13.5f)
                verticalLineToRelative(5.25f)
                curveTo(21f, 20f, 20f, 21f, 18.75f, 21f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.13f, 0f, 2.06f, 0.83f, 2.23f, 1.92f)
                lineToRelative(2.58f, -2.59f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                close()
                moveToRelative(-14f, 16.42f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6.75f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(8.25f, 0.75f)
                horizontalLineToRelative(6f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6.75f)
                close()
                moveToRelative(-2.25f, -15f)
                horizontalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6.75f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(2.25f, 4.81f)
                verticalLineToRelative(1.94f)
                horizontalLineToRelative(1.94f)
                lineToRelative(-1.94f, -1.94f)
                close()
                moveToRelative(3.62f, -5.92f)
                lineTo(13.2f, 6.57f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3.18f, 3.18f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(3.18f, -3.18f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-3.18f, -3.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _Apps24!!
    }

@Suppress("ObjectPropertyName")
private var _Apps24: ImageVector? = null
