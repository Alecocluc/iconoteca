package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerSettings16: ImageVector
    get() {
        if (_BeakerSettings16 != null) {
            return _BeakerSettings16!!
        }
        _BeakerSettings16 = ImageVector.Builder(
            name = "BeakerSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.44f, -0.12f, 0.88f, -0.34f, 1.26f)
                lineTo(4.05f, 9f)
                horizontalLineTo(6.6f)
                arcTo(5.52f, 5.52f, 0f, false, true, 9f, 6.6f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-1.54f, 7f)
                horizontalLineToRelative(2.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.39f, 4f)
                horizontalLineTo(3.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, -2.26f)
                lineTo(3.46f, 10f)
                close()
                moveToRelative(5.6f, -1.56f)
                arcToRelative(2f, 2f, 0f, false, true, -1.43f, 2.48f)
                lineToRelative(-0.46f, 0.12f)
                arcToRelative(4.71f, 4.71f, 0f, false, false, 0.01f, 1.01f)
                lineToRelative(0.35f, 0.09f)
                arcTo(2f, 2f, 0f, false, true, 9f, 14.66f)
                lineToRelative(-0.13f, 0.42f)
                curveToRelative(0.26f, 0.2f, 0.54f, 0.38f, 0.84f, 0.52f)
                lineToRelative(0.32f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 2.91f, 0f)
                lineToRelative(0.34f, 0.36f)
                curveToRelative(0.3f, -0.13f, 0.57f, -0.3f, 0.82f, -0.5f)
                lineToRelative(-0.16f, -0.55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.48f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -0.01f, -1.01f)
                lineToRelative(-0.35f, -0.09f)
                arcTo(2f, 2f, 0f, false, true, 14f, 8.34f)
                lineToRelative(0.13f, -0.42f)
                curveToRelative(-0.26f, -0.2f, -0.54f, -0.38f, -0.84f, -0.52f)
                lineToRelative(-0.32f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, true, -2.91f, 0f)
                lineToRelative(-0.34f, -0.36f)
                curveToRelative(-0.3f, 0.13f, -0.57f, 0.3f, -0.82f, 0.5f)
                lineToRelative(0.15f, 0.55f)
                close()
                moveToRelative(2.44f, 4.06f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _BeakerSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerSettings16: ImageVector? = null
