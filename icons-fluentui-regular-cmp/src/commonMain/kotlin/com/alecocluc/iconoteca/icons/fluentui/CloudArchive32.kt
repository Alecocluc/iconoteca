package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArchive32: ImageVector
    get() {
        if (_CloudArchive32 != null) {
            return _CloudArchive32!!
        }
        _CloudArchive32 = ImageVector.Builder(
            name = "CloudArchive32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 27.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(22f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(5.5f)
                close()
                moveTo(20.75f, 24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(16f, 5f)
                curveToRelative(1.7f, 0f, 3.68f, 0.56f, 5.26f, 1.85f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 2.7f, 5.2f)
                curveToRelative(1.37f, 0.17f, 2.7f, 0.69f, 3.78f, 1.51f)
                curveToRelative(0.52f, 0.4f, 0.98f, 0.89f, 1.35f, 1.44f)
                horizontalLineTo(26.3f)
                arcTo(5.9f, 5.9f, 0f, false, false, 23f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -2.2f, -0.87f, -3.67f, -2f, -4.6f)
                arcTo(6.46f, 6.46f, 0f, false, false, 16f, 7f)
                curveToRelative(-2.2f, 0f, -3.67f, 0.87f, -4.6f, 2f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                curveToRelative(-3.62f, 0f, -5f, 2.53f, -5f, 4f)
                curveToRelative(0f, 0.85f, 0.22f, 1.84f, 0.88f, 2.6f)
                curveTo(5.52f, 21.31f, 6.7f, 22f, 9f, 22f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                curveToRelative(-2.7f, 0f, -4.52f, -0.82f, -5.63f, -2.1f)
                arcTo(5.9f, 5.9f, 0f, false, true, 2f, 18f)
                curveToRelative(0f, -2.36f, 1.93f, -5.53f, 6.06f, -5.95f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 1.8f, -4.3f)
                arcTo(7.64f, 7.64f, 0f, false, true, 16f, 5f)
                close()
                moveToRelative(13.5f, 11.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(13f)
                close()
            }
        }.build()
        return _CloudArchive32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArchive32: ImageVector? = null
