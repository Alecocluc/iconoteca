package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clerk: ImageVector
    get() {
        if (_Clerk != null) {
            return _Clerk!!
        }
        _Clerk = ImageVector.Builder(
            name = "Clerk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.47f, 20.829f)
                lineToRelative(-2.881f, -2.881f)
                arcToRelative(0.572f, 0.572f, 0f, false, false, -0.7f, -0.084f)
                arcToRelative(6.854f, 6.854f, 0f, false, true, -7.081f, 0f)
                arcToRelative(0.576f, 0.576f, 0f, false, false, -0.7f, 0.084f)
                lineToRelative(-2.881f, 2.881f)
                arcToRelative(0.576f, 0.576f, 0f, false, false, -0.103f, 0.69f)
                arcToRelative(0.57f, 0.57f, 0f, false, false, 0.166f, 0.186f)
                arcToRelative(12f, 12f, 0f, false, false, 14.113f, 0f)
                arcToRelative(0.58f, 0.58f, 0f, false, false, 0.239f, -0.423f)
                arcToRelative(0.576f, 0.576f, 0f, false, false, -0.172f, -0.453f)
                close()
                moveToRelative(0.002f, -17.668f)
                lineToRelative(-2.88f, 2.88f)
                arcToRelative(0.569f, 0.569f, 0f, false, true, -0.701f, 0.084f)
                arcTo(6.857f, 6.857f, 0f, false, false, 8.724f, 8.08f)
                arcToRelative(6.862f, 6.862f, 0f, false, false, -1.222f, 3.692f)
                arcToRelative(6.86f, 6.86f, 0f, false, false, 0.978f, 3.764f)
                arcToRelative(0.573f, 0.573f, 0f, false, true, -0.083f, 0.699f)
                lineToRelative(-2.881f, 2.88f)
                arcToRelative(0.567f, 0.567f, 0f, false, true, -0.864f, -0.063f)
                arcTo(11.993f, 11.993f, 0f, false, true, 6.771f, 2.7f)
                arcToRelative(11.99f, 11.99f, 0f, false, true, 14.637f, -0.405f)
                arcToRelative(0.566f, 0.566f, 0f, false, true, 0.232f, 0.418f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.168f, 0.448f)
                close()
                moveToRelative(-7.118f, 12.261f)
                arcToRelative(3.427f, 3.427f, 0f, true, false, 0f, -6.854f)
                arcToRelative(3.427f, 3.427f, 0f, false, false, 0f, 6.854f)
                close()
            }
        }.build()
        return _Clerk!!
    }

@Suppress("ObjectPropertyName")
private var _Clerk: ImageVector? = null
