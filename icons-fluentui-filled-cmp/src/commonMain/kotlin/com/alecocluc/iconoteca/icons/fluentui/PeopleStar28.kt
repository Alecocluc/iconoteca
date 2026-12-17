package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleStar28: ImageVector
    get() {
        if (_PeopleStar28 != null) {
            return _PeopleStar28!!
        }
        _PeopleStar28 = ImageVector.Builder(
            name = "PeopleStar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 13f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(14f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.2f, 0f, 0.39f, 0.03f, 0.57f, 0.07f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -2.07f, 7.35f)
                curveToRelative(-0.98f, 0.36f, -2.2f, 0.58f, -3.75f, 0.58f)
                curveTo(2f, 23f, 2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(25f, 3.25f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-5.79f, -3.96f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.72f, 2.3f)
                horizontalLineToRelative(-2.32f)
                curveToRelative(-0.73f, 0f, -1.03f, 0.97f, -0.44f, 1.41f)
                lineToRelative(1.88f, 1.42f)
                lineToRelative(-0.72f, 2.3f)
                curveToRelative(-0.23f, 0.72f, 0.57f, 1.32f, 1.16f, 0.88f)
                lineToRelative(1.87f, -1.42f)
                lineToRelative(1.88f, 1.42f)
                curveToRelative(0.58f, 0.44f, 1.38f, -0.16f, 1.15f, -0.88f)
                lineToRelative(-0.72f, -2.3f)
                lineToRelative(1.88f, -1.42f)
                curveToRelative(0.59f, -0.44f, 0.29f, -1.41f, -0.44f, -1.41f)
                horizontalLineToRelative(-2.32f)
                lineToRelative(-0.72f, -2.3f)
                close()
            }
        }.build()
        return _PeopleStar28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar28: ImageVector? = null
