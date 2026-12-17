package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagSearch20: ImageVector
    get() {
        if (_TagSearch20 != null) {
            return _TagSearch20!!
        }
        _TagSearch20 = ImageVector.Builder(
            name = "TagSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(9.7f, 2.58f)
                arcTo(2f, 2f, 0f, false, true, 11.13f, 2f)
                lineToRelative(4.89f, 0.03f)
                arcToRelative(2f, 2f, 0f, false, true, 1.99f, 2f)
                verticalLineToRelative(4.95f)
                arcToRelative(2f, 2f, 0f, false, true, -0.58f, 1.42f)
                lineToRelative(-0.36f, 0.36f)
                curveToRelative(-0.2f, -0.27f, -0.44f, -0.51f, -0.7f, -0.72f)
                lineToRelative(0.35f, -0.35f)
                arcToRelative(1f, 1f, 0f, false, false, 0.3f, -0.7f)
                lineTo(17f, 4.02f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                lineTo(11.12f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.71f, 0.3f)
                lineTo(3.73f, 9.95f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(1f, 1f, 0f, false, false, 1.35f, 0.05f)
                curveToRelative(0.22f, 0.26f, 0.46f, 0.5f, 0.73f, 0.7f)
                arcToRelative(2f, 2f, 0f, false, true, -2.8f, -0.04f)
                lineToRelative(-4.94f, -4.95f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineTo(9.7f, 2.58f)
                close()
                moveToRelative(6.6f, 13.02f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(16.3f, 15.6f)
                close()
                moveToRelative(-0.3f, -2.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _TagSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _TagSearch20: ImageVector? = null
