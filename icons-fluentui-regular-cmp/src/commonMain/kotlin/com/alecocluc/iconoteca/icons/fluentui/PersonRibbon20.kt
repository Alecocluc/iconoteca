package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonRibbon20: ImageVector
    get() {
        if (_PersonRibbon20 != null) {
            return _PersonRibbon20!!
        }
        _PersonRibbon20 = ImageVector.Builder(
            name = "PersonRibbon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(1.06f, 0f, 2.08f, -0.13f, 3f, -0.39f)
                verticalLineToRelative(-1.04f)
                curveToRelative(-0.87f, 0.28f, -1.9f, 0.43f, -3f, 0.43f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, -4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, true, 4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(7.13f)
                curveToRelative(0.09f, -0.35f, 0.23f, -0.7f, 0.4f, -1f)
                horizontalLineTo(5.01f)
                close()
                moveToRelative(11f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(0.73f, 0f, 1.41f, -0.2f, 2f, -0.54f)
                verticalLineToRelative(2.29f)
                curveToRelative(0f, 0.2f, -0.21f, 0.31f, -0.38f, 0.21f)
                lineTo(16f, 18f)
                lineToRelative(-1.62f, 0.96f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.38f, -0.21f)
                verticalLineToRelative(-2.29f)
                curveToRelative(0.59f, 0.34f, 1.27f, 0.54f, 2f, 0.54f)
                close()
            }
        }.build()
        return _PersonRibbon20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRibbon20: ImageVector? = null
