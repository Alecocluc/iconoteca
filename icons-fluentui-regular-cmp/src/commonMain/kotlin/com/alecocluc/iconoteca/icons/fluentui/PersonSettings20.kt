package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSettings20: ImageVector
    get() {
        if (_PersonSettings20 != null) {
            return _PersonSettings20!!
        }
        _PersonSettings20 = ImageVector.Builder(
            name = "PersonSettings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(6f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.41f, 0f, 0.82f, -0.02f, 1.21f, -0.06f)
                arcTo(5.5f, 5.5f, 0f, false, true, 9.6f, 17f)
                arcTo(12f, 12f, 0f, false, true, 9f, 17f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, -4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, true, 3f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.6f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.66f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6.64f, 2.92f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.48f)
                lineToRelative(-0.16f, -0.55f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.37f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.36f)
                arcToRelative(2f, 2f, 0f, false, false, 2.9f, 0f)
                lineToRelative(0.33f, -0.35f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.32f, 0.84f, 0.52f)
                lineToRelative(-0.13f, 0.42f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.09f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, 0f, 1.01f)
                lineToRelative(-0.45f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 2.48f)
                lineToRelative(0.15f, 0.55f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.37f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.35f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.35f, -0.09f)
                arcToRelative(4.71f, 4.71f, 0f, false, true, 0f, -1.01f)
                lineToRelative(0.46f, -0.12f)
                close()
                moveToRelative(4.86f, 0.58f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _PersonSettings20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSettings20: ImageVector? = null
