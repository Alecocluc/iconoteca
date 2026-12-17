package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonRibbon20: ImageVector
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
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 10f, 18f)
                curveToRelative(1.06f, 0f, 2.08f, -0.13f, 3f, -0.39f)
                verticalLineToRelative(-1.96f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.47f, -4.65f)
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
