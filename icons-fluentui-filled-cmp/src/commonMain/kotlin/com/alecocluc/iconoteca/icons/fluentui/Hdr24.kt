package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Hdr24: ImageVector
    get() {
        if (_Hdr24 != null) {
            return _Hdr24!!
        }
        _Hdr24 = ImageVector.Builder(
            name = "Hdr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.75f, 3.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(6.75f)
                curveTo(2f, 4.95f, 3.46f, 3.5f, 5.25f, 3.5f)
                horizontalLineToRelative(13.5f)
                close()
                moveTo(8.38f, 9f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -0.62f, 0.53f)
                verticalLineToRelative(1.86f)
                horizontalLineTo(6.26f)
                verticalLineTo(9.54f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -1.24f, 0f)
                verticalLineTo(14.48f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, 1.24f, 0f)
                verticalLineToRelative(-1.84f)
                horizontalLineToRelative(1.48f)
                verticalLineToRelative(1.73f)
                lineToRelative(0.01f, 0.1f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, 1.24f, 0f)
                verticalLineTo(9.51f)
                arcTo(0.63f, 0.63f, 0f, false, false, 8.38f, 9f)
                close()
                moveToRelative(8.82f, 0.02f)
                horizontalLineTo(15.53f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -0.52f, 0.52f)
                verticalLineTo(14.48f)
                lineToRelative(0.03f, 0.1f)
                curveToRelative(0.18f, 0.59f, 1.11f, 0.56f, 1.21f, -0.1f)
                verticalLineToRelative(-1.86f)
                horizontalLineTo(17f)
                lineToRelative(0.8f, 1.99f)
                lineToRelative(0.05f, 0.09f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, 1.14f, -0.46f)
                lineToRelative(-0.03f, -0.1f)
                lineToRelative(-0.74f, -1.83f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.87f, -3.29f)
                horizontalLineToRelative(-0.15f)
                close()
                moveTo(11.38f, 9f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, -0.52f, 0.52f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(4.84f)
                curveToRelative(0.05f, 0.26f, 0.26f, 0.47f, 0.52f, 0.52f)
                horizontalLineToRelative(1.02f)
                arcTo(2.63f, 2.63f, 0f, false, false, 14f, 12.54f)
                verticalLineToRelative(-1.08f)
                arcToRelative(2.63f, 2.63f, 0f, false, false, -2.46f, -2.45f)
                horizontalLineToRelative(-0.16f)
                close()
                moveToRelative(0f, 1.25f)
                curveToRelative(0.71f, 0f, 1.3f, 0.54f, 1.36f, 1.24f)
                lineToRelative(0.01f, 0.13f)
                verticalLineToRelative(0.87f)
                arcToRelative(1.38f, 1.38f, 0f, false, true, -1.24f, 1.24f)
                horizontalLineToRelative(-0.26f)
                verticalLineToRelative(-3.48f)
                horizontalLineToRelative(0.13f)
                close()
                moveToRelative(4.87f, 0f)
                horizontalLineToRelative(0.95f)
                lineToRelative(0.1f, 0.01f)
                arcToRelative(0.55f, 0.55f, 0f, false, true, 0f, 1.1f)
                horizontalLineToRelative(-1.04f)
                verticalLineToRelative(-1.1f)
                close()
            }
        }.build()
        return _Hdr24!!
    }

@Suppress("ObjectPropertyName")
private var _Hdr24: ImageVector? = null
