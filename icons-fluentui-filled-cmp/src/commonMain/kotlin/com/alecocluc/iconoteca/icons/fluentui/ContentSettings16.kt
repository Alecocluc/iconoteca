package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContentSettings16: ImageVector
    get() {
        if (_ContentSettings16 != null) {
            return _ContentSettings16!!
        }
        _ContentSettings16 = ImageVector.Builder(
            name = "ContentSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 2f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 14f, 4.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.5f, -0.88f)
                verticalLineTo(5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.7f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(0.62f)
                curveToRelative(0.22f, 0.55f, 0.52f, 1.05f, 0.89f, 1.5f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(2.34f)
                curveToRelative(-0.4f, 0.28f, -0.77f, 0.62f, -1.08f, 1f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(1.2f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -0.41f, 3.3f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.23f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(1.5f, 2.72f)
                lineToRelative(0.36f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.86f)
                lineToRelative(-0.36f, 0.35f)
                curveToRelative(0.13f, 0.31f, 0.3f, 0.6f, 0.49f, 0.87f)
                lineToRelative(0.4f, -0.11f)
                arcToRelative(2f, 2f, 0f, false, true, 2.51f, 1.45f)
                lineToRelative(0.12f, 0.48f)
                arcToRelative(4.26f, 4.26f, 0f, false, false, 0.96f, 0f)
                lineToRelative(0.12f, -0.48f)
                arcToRelative(2f, 2f, 0f, false, true, 2.52f, -1.45f)
                lineToRelative(0.4f, 0.11f)
                curveToRelative(0.18f, -0.27f, 0.35f, -0.56f, 0.47f, -0.87f)
                lineToRelative(-0.35f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.86f)
                lineToRelative(0.35f, -0.35f)
                curveToRelative(-0.12f, -0.31f, -0.29f, -0.6f, -0.48f, -0.87f)
                lineToRelative(-0.4f, 0.11f)
                arcToRelative(2f, 2f, 0f, false, true, -2.51f, -1.45f)
                lineToRelative(-0.12f, -0.48f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.12f, 0.48f)
                arcToRelative(2f, 2f, 0f, false, true, -2.52f, 1.45f)
                lineToRelative(-0.4f, -0.11f)
                curveToRelative(-0.18f, 0.27f, -0.35f, 0.56f, -0.48f, 0.87f)
                close()
                moveToRelative(4f, 2.78f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ContentSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _ContentSettings16: ImageVector? = null
