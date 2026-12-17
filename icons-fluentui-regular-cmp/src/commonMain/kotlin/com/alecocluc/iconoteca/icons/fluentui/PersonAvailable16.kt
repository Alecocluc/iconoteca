package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAvailable16: ImageVector
    get() {
        if (_PersonAvailable16 != null) {
            return _PersonAvailable16!!
        }
        _PersonAvailable16 = ImageVector.Builder(
            name = "PersonAvailable16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4.89f, 0.74f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -2.62f, 1.75f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 4.5f)
                close()
                moveTo(6.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(4f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(2.35f, -6.35f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                lineToRelative(2.65f, -2.64f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(5.6f, 8f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 8f, 2f, 8.95f, 2f, 9.75f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.73f, 1.55f, 3.64f, 4.22f, 3.95f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.72f, -1.16f)
                curveTo(3.82f, 12.3f, 3f, 10.98f, 3f, 10f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.14f, 0.07f, -0.36f, 0.22f, -0.55f)
                curveToRelative(0.15f, -0.18f, 0.26f, -0.2f, 0.28f, -0.2f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                close()
            }
        }.build()
        return _PersonAvailable16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAvailable16: ImageVector? = null
