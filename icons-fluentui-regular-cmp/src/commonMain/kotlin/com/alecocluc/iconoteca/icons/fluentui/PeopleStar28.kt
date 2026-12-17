package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleStar28: ImageVector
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
                moveTo(9.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(-3f, 4.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(20f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-2f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.2f, 0f, 0.39f, 0.03f, 0.57f, 0.07f)
                curveToRelative(-0.44f, 0.43f, -0.84f, 0.9f, -1.17f, 1.43f)
                horizontalLineToRelative(-9.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.61f)
                lineToRelative(0.08f, 0.41f)
                curveToRelative(0.09f, 0.35f, 0.26f, 0.81f, 0.61f, 1.28f)
                curveToRelative(0.68f, 0.9f, 2.12f, 1.95f, 5.31f, 1.95f)
                curveToRelative(1.54f, 0f, 2.67f, -0.25f, 3.51f, -0.6f)
                curveToRelative(0.03f, 0.52f, 0.1f, 1.03f, 0.24f, 1.52f)
                curveToRelative(-0.99f, 0.36f, -2.22f, 0.58f, -3.75f, 0.58f)
                curveTo(5.94f, 23f, 4f, 21.8f, 3f, 20.45f)
                arcToRelative(5.09f, 5.09f, 0f, false, true, -1f, -2.67f)
                verticalLineToRelative(-0.53f)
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
