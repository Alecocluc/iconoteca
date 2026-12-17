package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenPerson28: ImageVector
    get() {
        if (_ShareScreenPerson28 != null) {
            return _ShareScreenPerson28!!
        }
        _ShareScreenPerson28 = ImageVector.Builder(
            name = "ShareScreenPerson28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(9.32f)
                curveToRelative(-0.05f, -0.25f, -0.07f, -0.5f, -0.07f, -0.75f)
                verticalLineToRelative(-0.2f)
                arcTo(3.04f, 3.04f, 0f, false, true, 18.05f, 20f)
                horizontalLineToRelative(0.8f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, 2.65f, -7f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 3.75f)
                arcToRelative(0.25f, 0.25f, 0f, true, false, 0.5f, 0f)
                verticalLineToRelative(-9f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(24.5f, 17f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(2.5f, 6.25f)
                curveToRelative(0f, 1.87f, -1.57f, 3.75f, -5.5f, 3.75f)
                curveToRelative(-3.93f, 0f, -5.5f, -1.88f, -5.5f, -3.75f)
                verticalLineToRelative(-0.2f)
                curveToRelative(0f, -1.13f, 0.92f, -2.05f, 2.05f, -2.05f)
                horizontalLineToRelative(6.9f)
                curveToRelative(1.13f, 0f, 2.05f, 0.92f, 2.05f, 2.04f)
                verticalLineToRelative(0.21f)
                close()
            }
        }.build()
        return _ShareScreenPerson28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPerson28: ImageVector? = null
